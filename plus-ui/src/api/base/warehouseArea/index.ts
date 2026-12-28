import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { WarehouseAreaVO, WarehouseAreaForm, WarehouseAreaQuery } from '@/api/base/warehouseArea/types';

/**
 * 查询库区列表
 * @param query
 * @returns {*}
 */

export const listWarehouseArea = (query?: WarehouseAreaQuery): AxiosPromise<WarehouseAreaVO[]> => {
  return request({
    url: '/base/warehouseArea/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询库区列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllWarehouseArea = (query?: WarehouseAreaQuery): AxiosPromise<WarehouseAreaVO[]> => {
  return request({
    url: '/base/warehouseArea/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询库区详细
 * @param id
 */
export const getWarehouseArea = (id: string | number): AxiosPromise<WarehouseAreaVO> => {
  return request({
    url: '/base/warehouseArea/' + id,
    method: 'get'
  });
};

/**
 * 新增库区
 * @param data
 */
export const addWarehouseArea = (data: WarehouseAreaForm) => {
  return request({
    url: '/base/warehouseArea',
    method: 'post',
    data: data
  });
};

/**
 * 修改库区
 * @param data
 */
export const updateWarehouseArea = (data: WarehouseAreaForm) => {
  return request({
    url: '/base/warehouseArea',
    method: 'put',
    data: data
  });
};

/**
 * 删除库区
 * @param id
 */
export const delWarehouseArea = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/warehouseArea/' + id,
    method: 'delete'
  });
};

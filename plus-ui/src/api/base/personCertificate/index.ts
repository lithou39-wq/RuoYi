import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PersonCertificateVO, PersonCertificateForm, PersonCertificateQuery } from '@/api/base/personCertificate/types';

/**
 * 查询人员资质信息列表
 * @param query
 * @returns {*}
 */

export const listPersonCertificate = (query?: PersonCertificateQuery): AxiosPromise<PersonCertificateVO[]> => {
  return request({
    url: '/base/personCertificate/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员资质信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllPersonCertificate = (query?: PersonCertificateQuery): AxiosPromise<PersonCertificateVO[]> => {
  return request({
    url: '/base/personCertificate/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员资质信息详细
 * @param id
 */
export const getPersonCertificate = (id: string | number): AxiosPromise<PersonCertificateVO> => {
  return request({
    url: '/base/personCertificate/' + id,
    method: 'get'
  });
};

/**
 * 新增人员资质信息
 * @param data
 */
export const addPersonCertificate = (data: PersonCertificateForm) => {
  return request({
    url: '/base/personCertificate',
    method: 'post',
    data: data
  });
};

/**
 * 修改人员资质信息
 * @param data
 */
export const updatePersonCertificate = (data: PersonCertificateForm) => {
  return request({
    url: '/base/personCertificate',
    method: 'put',
    data: data
  });
};

/**
 * 删除人员资质信息
 * @param id
 */
export const delPersonCertificate = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/personCertificate/' + id,
    method: 'delete'
  });
};
